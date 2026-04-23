<?php
// app/code/Bootcamp/HelloWorld/registration.php

use Magento\Framework\Component\ComponentRegistrar;

ComponentRegistrar::register(
    ComponentRegistrar::MODULE,
    'Bootcamp_CatalogApi',
    __DIR__
);